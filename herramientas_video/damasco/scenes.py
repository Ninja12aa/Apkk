from PIL import ImageDraw
def sparkle(c, x, y, r):
    d = ImageDraw.Draw(c)
    d.polygon([(x, y - r), (x + r * .25, y - r * .25), (x + r, y), (x + r * .25, y + r * .25),
               (x, y + r), (x - r * .25, y + r * .25), (x - r, y), (x - r * .25, y - r * .25)], fill=(255, 240, 120))

# sents: texto para la voz (con etiquetas de emoción de ElevenLabs v3); los subtítulos se limpian solos
SCENES = [
    dict(key='hook', chip=('DAMASCO', 'El secreto perdido'),
         sents=['[inhales] Hace mil años... [excited] ¡una espada podía cortar un pañuelo de seda, en el aire!',
                'Y durante siglos, [whispers] nadie en Europa supo cómo la hacían.',
                '[excited] ¡Hoy te voy a mostrar cómo nace una! [inhales] Y al final... [mysterious] te diré si la leyenda más famosa es cierta.']),
    dict(key='steel', chip=('PASO 1', 'El acero'),
         sents=['[inhales] Todo empieza con dos tipos de acero.',
                'Uno es duro... pero frágil. El otro es blando... pero flexible.',
                'Por separado, son un problema. [excited] ¡Juntos, son una obra maestra!']),
    dict(key='forge', chip=('PASO 2', 'La forja'),
         sents=['Las capas se calientan a más de mil grados... hasta brillar casi amarillas.',
                '[softly] A esa temperatura, el acero se suelda... sin fundirse.']),
    dict(key='fold', chip=('PASO 3', 'Doblar y repetir'),
         sents=['[excited] ¡Aquí viene lo increíble! El herrero golpea, estira, y dobla la barra sobre sí misma.',
                'Cada doblez duplica las capas. Cuatro... ocho... dieciséis... treinta y dos.',
                '[exhales] [excited] ¡Y de pronto, ya son cientos!']),
    dict(key='twist', chip=('PASO 4', 'Retorcer'),
         sents=['Para crear el dibujo, el herrero retuerce la barra como una soga.',
                'Y la vuelve a aplanar. Cada giro cambia el patrón.',
                '[softly] Es como una huella digital... no hay dos iguales.']),
    dict(key='quench', chip=('PASO 5', 'El temple'),
         sents=['Luego se afila, y llega el momento más peligroso: [whispers] el temple.',
                'Se calienta... y se enfría de golpe, en agua.',
                '[whispers] Si algo falla... la hoja se rompe.']),
    dict(key='acid', chip=('PASO 6', 'El ácido'),
         sents=['[softly] Y ahora... el momento mágico.',
                'La hoja se baña en un ácido suave. El acero blando se oscurece primero...',
                '[excited] ¡y de pronto aparece el dibujo! Ondas, ríos, un mapa dentro del metal.']),
    dict(key='end', chip=('LA VERDAD', '¿Mito?'),
         sents=['¿Y el mito? Las espadas originales venían de un acero llamado wootz, en la India, y esa técnica se perdió.',
                'Las de hoy imitan su aspecto, y son excelentes. Pero la leyenda de que cortan cualquier cosa... es exagerada.',
                '[excited] Comenta: ¿alguna vez viste una de verdad? Si te gustó, dale like.',
                'Y sígueme para más historias increíbles.']),
]
