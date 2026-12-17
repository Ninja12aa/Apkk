import math
from PIL import ImageDraw


def sparkle(c, x, y, r):
    d = ImageDraw.Draw(c)
    d.polygon([(x, y - r), (x + r * .25, y - r * .25), (x + r, y), (x + r * .25, y + r * .25),
               (x, y + r), (x - r * .25, y + r * .25), (x - r, y), (x - r * .25, y - r * .25)], fill=(255, 240, 120))


SCENES = [
    dict(key='hook', chip=('LOMBRIZ', 'Tu vida bajo tierra'),
         sents=['Imagina despertar ciega, sin patas, y rodeada de tierra.', 'Hoy vas a vivir como una lombriz. Y al final te diré si el mito más famoso es verdad.']),
    dict(key='egg', chip=('DÍA 1', 'El capullo'),
         sents=['Naces de un capullo pequeño, del tamaño de un grano de arroz.', 'Y desde el primer día, ya sabes cavar.']),
    dict(key='body', chip=('TU CUERPO', 'Dato 1'),
         sents=['No tienes ojos, pero sientes la luz con la piel.', 'Y respiras por esa misma piel, por eso necesitas estar siempre húmeda.']),
    dict(key='hearts', chip=('DATO 2', 'Corazones'),
         sents=['Pero espera, hay algo más raro: tienes cinco corazones.', 'Aunque técnicamente son cinco pares de vasos que bombean sangre.']),
    dict(key='work', chip=('TU TRABAJO', 'Superpoder'),
         sents=['Comes tierra y hojas muertas, todo el día.', 'Y lo que dejas atrás es oro: abono natural que alimenta a las plantas.']),
    dict(key='danger', chip=('PELIGRO', 'Arriba'),
         sents=['Cuando llueve, sales a la superficie.', 'Y ahí te esperan los pájaros, el sol y los pies de los humanos.']),
    dict(key='myth', chip=('EL MITO', '¿Verdad?'),
         sents=['Y ahora, la respuesta. Si cortan una lombriz en dos, ¿salen dos?', 'No. La parte de la cabeza puede sobrevivir y regenerar la cola, pero la otra mitad casi siempre muere.']),
    dict(key='end', chip=('TU TURNO', 'Comenta'),
         sents=['Sin lombrices, el suelo del mundo no sería fértil.', 'Comenta: ¿cuál dato no sabías? Y si te gustó, dale like.', 'Sígueme para más historias increíbles.']),
]
