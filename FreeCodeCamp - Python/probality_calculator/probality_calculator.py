import copy
import random

class Hat:
    def __init__(self,red=None, yellow=None, orange=None, black=None, blue=None, pink=None, striped=None, green=None, test=None):
        self.hat = {}
        self.contents = []

        for name, value in locals().items():
            if value != None:
                self.hat.update({str(name): value})

        self.hat.pop("self")

        for i in self.hat:
            for j in range(self.hat[i]):
                self.contents.append(i)

    def draw(self, amount):
        test2 = self.contents.copy()
        drawnedColours = []
        if amount < len(test2):
            for i in range(amount):
                pickedColour = random.choice(test2)
                drawnedColours.append(pickedColour)
                test2.remove(pickedColour)
        elif amount>= len(test2):
            for i in test2:
                drawnedColours.append(i)

        return drawnedColours


def experiment(hat=None, expected_balls=None, num_balls_drawn=None, num_experiments=None):
    m = 0
    expected_colours = list(expected_balls.keys())
    expected_quanity = list(expected_balls.values())


    for i in range(num_experiments):
        drawnedColours = hat.draw(num_balls_drawn)
        picked = []
        matched = []

        for j in expected_colours:
            picked.append(drawnedColours.count(j))

        for j in range(len(picked)):
            matched.append(picked[j]>= expected_quanity[j])

        if matched.count(True) == len(expected_quanity):
            m+= 1


    return round(m/num_experiments, 3)


hat1 = Hat(black=6, red=4, green=3)
print(experiment(hat=hat1, expected_balls={"red":2, "green":1}, num_balls_drawn=5, num_experiments=2000))



