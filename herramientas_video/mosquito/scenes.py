import math
from PIL import ImageDraw


def sparkle(c, x, y, r):
    d = ImageDraw.Draw(c)
    d.polygon([(x, y - r), (x + r * .25, y - r * .25), (x + r, y), (x + r * .25, y + r * .25),
               (x, y + r), (x - r * .25, y + r * .25), (x - r, y), (x - r * .25, y - r * .25)], fill=(255, 240, 120))


SCENES = [
    dict(key='hook', chip=('MOSQUITO', 'Tu vida en 1 minuto'),
         sents=['¿Cómo sería tu vida si nacieras siendo un mosquito?',
                'Spoiler: corta, peligrosa, y con muchísima sed.']),
    dict(key='egg', chip=('DÍA 0', 'El huevo'),
         sents=['Todo empieza en un charco, dentro de un huevo diminuto.',
                'Tu mamá te dejó flotando en el agua, y se fue.']),
    dict(key='larva', chip=('DÍAS 1 A 7', 'La larva'),
         sents=['Eres una larva. Vives de cabeza, respiras por un tubito, y comes algas durante una semana.']),
    dict(key='pupa', chip=('DÍAS 8 Y 9', 'La pupa'),
         sents=['Luego te encierras en una pupa, y dos días después... ¡sales volando!']),
    dict(key='fly', chip=('ADULTO', 'Ya puedes volar'),
         sents=['Ahora pesas dos miligramos, y aleteas cientos de veces por segundo.',
                'Por eso zumbas.']),
    dict(key='bite', chip=('LA SED', 'Machos y hembras'),
         sents=['Si eres macho, vives de néctar.',
                'Pero si eres hembra, necesitas sangre para tus huevos, y detectas el aliento humano desde muy lejos.']),
    dict(key='swat', chip=('PELIGRO', 'Los humanos'),
         sents=['Pero cuidado.', 'Una sola palmada... y se acabó todo.']),
    dict(key='end', chip=('EL FINAL', 'Unas semanas de vida'),
         sents=['Vivirás pocas semanas. Y aun así, los mosquitos son los animales más mortales para los humanos.',
                'Sígueme para más historias increíbles.']),
]
