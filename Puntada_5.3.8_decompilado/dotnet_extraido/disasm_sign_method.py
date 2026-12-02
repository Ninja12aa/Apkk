import dnfile
from dncil.cil.body import CilMethodBody
from dncil.cil.body.reader import CilMethodBodyReaderBase
from dncil.cil.opcode import OpCodes
from dncil.cil.enums import OperandType

PATH = 'dlls_decompressed/Puntada.dll'
pe = dnfile.dnPE(PATH)
md = pe.net.mdtables

class PEReader(CilMethodBodyReaderBase):
    def __init__(self, pe, rva):
        self.pe = pe
        self.pos = rva
    def read(self, n):
        data = self.pe.get_data(rva=self.pos, length=n)
        self.pos += n
        return data
    def tell(self):
        return self.pos
    def seek(self, rva):
        self.pos = rva
        return self.pos

# resolve string from #US heap by token
def resolve_user_string(token_value):
    try:
        off = token_value & 0x00FFFFFF
        s = pe.net.user_strings.get(off)
        return str(s.value) if s else None
    except Exception as e:
        return None

# build method -> owning type map
typedefs = list(md.TypeDef.rows)
methods = list(md.MethodDef.rows)

# TypeDef rows have MethodList pointing to first MethodDef index (1-based) for that type;
# ranges run until next type's MethodList.
def method_index_of(row):
    if not row.MethodList:
        return 1 << 30  # sentinel large for types with no methods
    return row.MethodList[0].row_index

type_method_start = [method_index_of(t) for t in typedefs]
type_names = [str(t.TypeName) for t in typedefs]

def owner_type_for_method_row_index(idx1based):
    # find greatest start <= idx1based
    best = None
    for name, start in zip(type_names, type_method_start):
        if start <= idx1based:
            if best is None or start > best[1]:
                best = (name, start)
    return best[0] if best else '?'

results = []
for i, m in enumerate(methods, start=1):
    if not m.Rva:
        continue
    try:
        reader = PEReader(pe, m.Rva)
        body = CilMethodBody(reader)
    except Exception as e:
        continue
    for insn in body.instructions:
        if insn.opcode.operand_type == OperandType.InlineString:
            s = resolve_user_string(insn.operand.value)
            if s == 'cwi0206132q1':
                owner = owner_type_for_method_row_index(i)
                results.append((owner, str(m.Name), i))

print("Methods using the literal:")
for r in results:
    print(r)
