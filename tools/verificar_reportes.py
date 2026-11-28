from pathlib import Path
import xml.etree.ElementTree as ET
import sys, os
root=Path(__file__).resolve().parents[1]
files=list((root/'app/build/test-results/testDebugUnitTest').glob('TEST-*.xml'))
all_cases=[c for f in files for c in ET.parse(f).getroot().iter('testcase')]
new=[c for c in all_cases if c.get('classname','').endswith('.RegresionRuralSOSV2Test')]
def passed(c): return not any(c.find(x) is not None for x in ('failure','error','skipped'))
legacy=[c for c in all_cases if c not in new]
text=f'Pruebas nuevas: {sum(map(passed,new))}/{len(new)}; anteriores: {sum(map(passed,legacy))}/{len(legacy)}; total: {sum(map(passed,all_cases))}/{len(all_cases)}'
print(text)
if os.getenv('GITHUB_STEP_SUMMARY'):
    with open(os.environ['GITHUB_STEP_SUMMARY'],'a') as out: out.write('## Resultados JUnit\n'+text+'\n')
if len(new)!=18 or len(legacy)<22 or not all(map(passed,all_cases)): sys.exit(1)
