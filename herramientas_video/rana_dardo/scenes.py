import math
from PIL import ImageDraw


def sparkle(c, x, y, r):
    d = ImageDraw.Draw(c)
    d.polygon([(x, y - r), (x + r * .25, y - r * .25), (x + r, y), (x + r * .25, y + r * .25),
               (x, y + r), (x - r * .25, y + r * .25), (x - r, y), (x - r * .25, y - r * .25)], fill=(255, 240, 120))


SCENES = [
    dict(key='hook', chip=('RANA DARDO', 'Veneno de la selva'),
         sents=['Es del tamaño de un dedo, y su veneno ha cazado monos durante siglos.', 'Así lo usaban los cazadores.']),
    dict(key='where', chip=('COLOMBIA', 'Pueblo Emberá'),
         sents=['Todo pasa en las selvas del Chocó, en Colombia.', 'Allí, los cazadores del pueblo Emberá conocen a esta rana desde hace generaciones.']),
    dict(key='frog', chip=('LA RANA', 'Phyllobates'),
         sents=['Existen cientos de ranas venenosas, pero solo tres se usaban para cazar.', 'La más peligrosa es la rana dorada.', 'Su color brillante avisa: no me toques.']),
    dict(key='venom', chip=('EL VENENO', 'Batracotoxina'),
         sents=['Su piel produce una toxina llamada batracotoxina.', 'Una sola rana tiene veneno suficiente para decenas de dardos.']),
    dict(key='prep', chip=('EL DARDO', 'Paso a paso'),
         sents=['El cazador frota la punta del dardo en la espalda de la rana.', 'A veces la acerca al fuego para que suelte más veneno.', 'Y el dardo queda listo por mucho tiempo.']),
    dict(key='hunt', chip=('LA CACERÍA', 'Cerbatana'),
         sents=['Luego lo mete en la cerbatana, un tubo largo de madera.', 'Un soplido fuerte, y el dardo vuela sin hacer ruido.', 'El animal queda paralizado en pocos minutos.']),
    dict(key='secret', chip=('EL SECRETO', 'Su dieta'),
         sents=['Lo más raro: las ranas no fabrican el veneno solas.', 'Lo sacan de los insectos que comen en la selva.', 'Por eso, las ranas criadas en cautiverio no son venenosas.']),
    dict(key='end', chip=('EL FINAL', 'Sabiduría ancestral'),
         sents=['Hoy, estas ranas están en peligro por la deforestación.', 'Un animal minúsculo, con un poder enorme.', 'Sígueme para más historias increíbles.']),
]
