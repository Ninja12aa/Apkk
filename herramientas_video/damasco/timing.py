# Marcas de tiempo por escena (sin bpy): las usan escenas 3D, overlays y audio
def marks(key, sents):
    M = {}
    s = sents
    if key == 'fold':
        t = s[1]['text']; n = len(t)
        def at(word):
            i = t.lower().find(word); return s[1]['start'] + s[1]['dur'] * (i / n if i >= 0 else .5)
        F = [s[0]['start'] + s[0]['dur'] * .93, at('ocho') - .05, at('dieciséis') - .05, at('treinta') - .05]
        counts = [4, 8, 16, 32]
        M['folds'] = list(zip(F, counts))
        c0 = s[2]['start']
        M['hundreds'] = c0 + .3
        st = []
        for f in F: st += [f - .8, f - .42]
        st += [F[0] - 2.6, F[0] - 2.2, F[0] - 1.7, F[0] - 1.25]
        st += [c0 + .1 + .33 * i for i in range(6)]
        M['strikes'] = sorted(x for x in st if x > .6)
    if key == 'hook':
        M['cut'] = s[0]['start'] + s[0]['dur'] * .62
    if key == 'acid':
        M['reveal'] = s[2]['start'] + .15
    if key == 'quench':
        M['dip'] = s[1]['start'] + .9
    if key == 'forge':
        M['out'] = s[1]['start'] + s[1]['dur'] * .6
    if key == 'twist':
        M['t0'] = s[0]['start'] + 1.2; M['t1'] = s[1]['start'] - .2; M['flat'] = s[1]['start'] + .4
    M['sents'] = [(x['start'], x['dur']) for x in s]
    return M
