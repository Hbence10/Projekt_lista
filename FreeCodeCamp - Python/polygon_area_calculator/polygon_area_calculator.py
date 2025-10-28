import math

class Rectangle:
    def __init__(self, width, height):
        self.width = width
        self.heigth = height

    def set_width(self, newWidth):
        self.width = newWidth

    def set_height(self, newHeight):
        self.heigth = newHeight

    def get_area(self):
        return self.heigth * self.width

    def get_perimeter(self):
        return (2 * self.width) + (2 * self.heigth)

    def get_diagonal(self):
        return (self.width ** 2 + self.heigth ** 2) ** .5

    def get_picture(self):
        shape = ""
        if self.width >= 50 or self.heigth >= 50:
            return "Too big for picture."
        else:
            for i in range(0, self.heigth, 1):
                for i in range(0, self.width, 1):
                    shape += "*"
                shape += "\n"

        return shape

    def get_amount_inside(self, shape):
        return math.floor((self.width / shape.width) * (self.heigth / shape.heigth))


    def __str__(self):
        return "Rectangle(" + "width=" + str(self.width) + ", height=" + str(self.heigth) + ")"

class Square(Rectangle):
    def __init__(self, side):
        self.side = side
        self.width = side
        self.heigth = side

    def get_picture(self):
        shape = ""
        for i in range(0, self.side, 1):
            for j in range(0, self.side, 1):
                shape += "*"
            shape += "\n"
        return shape

    def get_area(self):
        return self.side * self.side

    def get_perimeter(self):
        return 2 * self.side + 2 * self.side

    def get_diagonal(self):
        return (self.side ** 2 + self.side ** 2) ** .5

    def set_side(self, newSide):
        self.side = newSide

    def set_height(self, newHeight):
        self.side = newHeight
        self.heigth = newHeight

    def set_width(self, newWidth):
        self.side = newWidth
        self.width = newWidth

    def __str__(self):
        return "Square(" + "side=" + str(self.side) + ")"
    pass
