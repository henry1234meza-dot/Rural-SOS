package com.example.ruralsos;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.ServiceState;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

import com.example.ruralsos.refactor.system.EstadoSistema;
import com.example.ruralsos.refactor.system.EstadoSistemaService;

public class PrincipalActivity extends ActividadBase {

    private ConnectivityManager connectivityManager;
    private ConnectivityManager.NetworkCallback networkCallback;
    private BroadcastReceiver legacyConnectivityReceiver;
    private boolean connectivityListenerRegistered = false;
    private TelephonyManager telephonyManager;
    private PhoneStateListener phoneStateListener;
    private boolean phoneStateListenerRegistered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_principal);
        new Thread(() -> SosRetryManager.reintentar(this)).start();
        if (SosRetryManager.hayPendientes(this)) {
            SosRetryManager.programarReintento(this);
        }

        String user = getSharedPreferences("data", 0).getString("user", "admin");
        TextView txtWelcome = findViewById(R.id.txtWelcome);
        txtWelcome.setText(tr("Hola, ") + user);

        setupMainButtons();
        setupBottomNavigation();
        setupTopBar();
        setupEmergencyConfiguration();
        updateTrafficLightIndicators();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateTrafficLightIndicators();
    }

    @Override
    protected void onStart() {
        super.onStart();
        registerConnectivityListener();
        registerMobileSignalListener();
        updateTrafficLightIndicators();
    }

    @Override
    protected void onStop() {
        unregisterConnectivityListener();
        unregisterMobileSignalListener();
        super.onStop();
    }

    private void setupEmergencyConfiguration() {
        android.content.SharedPreferences sp = getSharedPreferences("data", 0);
        String email = sp.getString("email", "").toLowerCase();
        boolean accepted = sp.getBoolean("consent_" + email, false);
        View card = findViewById(R.id.cardEmergencySetup);
        card.setVisibility(accepted ? View.GONE : View.VISIBLE);
        findViewById(R.id.btnSetupNow).setOnClickListener(v -> go(ConsentimientoActivity.class));
        findViewById(R.id.btnSetupLater).setOnClickListener(v -> card.setVisibility(View.GONE));
    }

    private void setupMainButtons() {
        findViewById(R.id.btnSOS).setOnClickListener(v -> go(EnviandoAlertaActivity.class));
        findViewById(R.id.btnLocation).setOnClickListener(v -> go(UbicacionActivity.class));
        findViewById(R.id.btnContacts).setOnClickListener(v -> go(ContactosEmergenciaActivity.class));
        findViewById(R.id.btnHealth).setOnClickListener(v -> go(CentrosSaludActivity.class));
        findViewById(R.id.btnMedicalData).setOnClickListener(v -> go(DatosMedicosActivity.class));
        findViewById(R.id.btnGuide).setOnClickListener(v -> go(OrientacionActivity.class));
        if (getSharedPreferences("data",0).getBoolean("easy_mode",false)) {
            Button sos = findViewById(R.id.btnSOS); sos.setText(tr("🆘\nAYUDA")); sos.setTextSize(42);
            ((Button)findViewById(R.id.btnLocation)).setText(tr("📍\nUBICACIÓN"));
            ((Button)findViewById(R.id.btnContacts)).setText(tr("📞\nCONTACTOS"));
            ((Button)findViewById(R.id.btnHealth)).setText(tr("🏥\nSALUD"));
            ((Button)findViewById(R.id.btnGuide)).setText(tr("❤️\nAUXILIOS"));
        }
    }

    private void setupBottomNavigation() {
        findViewById(R.id.navHome).setOnClickListener(v -> toast("Ya estás en inicio"));
        findViewById(R.id.navEmergency).setOnClickListener(v -> go(EmergenciaActivity.class));
        findViewById(R.id.navHistory).setOnClickListener(v -> go(HistorialActivity.class));
        findViewById(R.id.btnProfile).setOnClickListener(v -> go(PerfilUsuarioActivity.class));
    }

    private void setupTopBar() {
        findViewById(R.id.btnMenu).setOnClickListener(v -> openSmartMenu());
        findViewById(R.id.btnNotify).setOnClickListener(v -> showNotifications());
    }

    private void updateTrafficLightIndicators() {
        setMobileNetworkTrafficLight();
        setInternetTrafficLight();
        setGpsTrafficLight();
        setOfflineTrafficLight();
        setSatelliteTrafficLight();
    }

    private void setMobileNetworkTrafficLight() {
        aplicarEstado(R.id.txtNetwork, R.id.dotNetwork, EstadoSistemaService.redMovil(this));
    }

    private void setInternetTrafficLight() {
        aplicarEstado(R.id.txtInternet, R.id.dotInternet, EstadoSistemaService.internet(this));
    }

    private void registerMobileSignalListener() {
        if (phoneStateListenerRegistered) return;
        if (Build.VERSION.SDK_INT >= 23
                && checkSelfPermission(Manifest.permission.READ_PHONE_STATE) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        try {
            telephonyManager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
            if (telephonyManager == null) return;

            phoneStateListener = new PhoneStateListener() {
                @Override
                public void onServiceStateChanged(ServiceState serviceState) {
                    super.onServiceStateChanged(serviceState);
                    runOnUiThread(() -> updateTrafficLightIndicators());
                    if (serviceState != null && serviceState.getState() == ServiceState.STATE_IN_SERVICE) {
                        SosRetryManager.reintentarAhoraAsync(PrincipalActivity.this);
                    }
                }
            };
            telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_SERVICE_STATE);
            phoneStateListenerRegistered = true;
        } catch (Exception ignored) {
            phoneStateListenerRegistered = false;
        }
    }

    private void unregisterMobileSignalListener() {
        if (!phoneStateListenerRegistered) return;
        try {
            if (telephonyManager != null && phoneStateListener != null) {
                telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_NONE);
            }
        } catch (Exception ignored) {
        }
        phoneStateListenerRegistered = false;
        phoneStateListener = null;
    }

    private void registerConnectivityListener() {
        if (connectivityListenerRegistered) return;
        connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager == null) return;

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                networkCallback = new ConnectivityManager.NetworkCallback() {
                    @Override
                    public void onAvailable(Network network) {
                        runOnUiThread(() -> updateTrafficLightIndicators());
                        SosRetryManager.reintentarAhoraAsync(PrincipalActivity.this);
                    }

                    @Override
                    public void onLost(Network network) {
                        runOnUiThread(() -> updateTrafficLightIndicators());
                    }

                    @Override
                    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                        runOnUiThread(() -> updateTrafficLightIndicators());
                        if (networkCapabilities != null &&
                                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)) {
                            SosRetryManager.reintentarAhoraAsync(PrincipalActivity.this);
                        }
                    }
                };
                connectivityManager.registerDefaultNetworkCallback(networkCallback);
            } else {
                legacyConnectivityReceiver = new BroadcastReceiver() {
                    @Override
                    public void onReceive(Context context, Intent intent) {
                        updateTrafficLightIndicators();
                        SosRetryManager.reintentarAhoraAsync(PrincipalActivity.this);
                    }
                };
                registerReceiver(legacyConnectivityReceiver,
                        new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION));
            }
            connectivityListenerRegistered = true;
        } catch (Exception ignored) {
            connectivityListenerRegistered = false;
        }
    }

    private void unregisterConnectivityListener() {
        if (!connectivityListenerRegistered) return;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && networkCallback != null && connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
                networkCallback = null;
            } else if (legacyConnectivityReceiver != null) {
                unregisterReceiver(legacyConnectivityReceiver);
                legacyConnectivityReceiver = null;
            }
        } catch (Exception ignored) {
        }
        connectivityListenerRegistered = false;
    }

    private void setSatelliteTrafficLight() {
        aplicarEstado(R.id.txtSatellite, R.id.dotSatellite, EstadoSistemaService.satelite(this));
    }

    private void setGpsTrafficLight() {
        aplicarEstado(R.id.txtGps, R.id.dotGps, EstadoSistemaService.gps(this));
    }

    private void setOfflineTrafficLight() {
        aplicarEstado(R.id.txtOffline, R.id.dotOffline, EstadoSistemaService.offline(this));
    }


    private void aplicarEstado(int textViewId, int dotViewId, EstadoSistema estado) {
        ((TextView) findViewById(textViewId)).setText(tr(estado.getTexto()));
        colorDot(dotViewId, estado.getColor());
    }

    private void colorDot(int viewId, int color) {
        View dot = findViewById(viewId);
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.OVAL);
        d.setColor(color);
        d.setSize(dp(16), dp(16));
        dot.setBackground(d);
    }

    private void openSmartMenu() {
        String[] opciones = {
                tr("🚨 Activar SOS"),
                tr("📍 Mi ubicación GPS"),
                tr("🏥 Centros de salud cercanos"),
                tr("📘 Primeros auxilios"),
                tr("🌐 Idioma / Quechua"),
                tr("⚙️ Configuración"),
                tr("🚪 Cerrar sesión")
        };

        new AlertDialog.Builder(this)
                .setTitle(tr("RuralSOS v1"))
                .setItems(opciones, (dialog, which) -> {
                    switch (which) {
                        case 0: go(EnviandoAlertaActivity.class); break;
                        case 1: go(UbicacionActivity.class); break;
                        case 2: go(CentrosSaludActivity.class); break;
                        case 3: go(OrientacionActivity.class); break;
                        case 4:
                        case 5: go(ConfiguracionActivity.class); break;
                        case 6:
                            getSharedPreferences("data", 0).edit().putBoolean("logged_in", false).remove("user").apply();
                            go(InicioSesionActivity.class);
                            finish();
                            break;
                    }
                })
                .setNegativeButton(tr("Cerrar"), null)
                .show();
    }

    private void showNotifications() {
        new AlertDialog.Builder(this)
                .setTitle(tr("Notificaciones RuralSOS v1"))
                .setMessage(tr("✅ GPS listo\n\n✅ Modo offline activo\n\n✅ Quechua disponible\n\nNo tienes alertas nuevas."))
                .setPositiveButton(tr("Entendido"), null)
                .show();
    }

}
