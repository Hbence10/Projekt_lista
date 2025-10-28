import math

class Category:
    def __init__(self, name):
        self.name = name
        self.ledger = []
        self.balance = 0
        self.withdrawAmount = 0

    def deposit(self, amount, description=""):
        self.ledger.append({"amount": amount, "description": description})
        self.balance += amount

    def withdraw(self, amount, description=""):
        self.ledger.append({"amount": amount * -1, "description": description})
        if self.balance - amount >= 0:
            self.balance -= amount
            self.withdrawAmount += amount
            return True
        else:
            return False

    def get_balance(self):
        return self.balance

    def transfer(self, amount, another_budget):
        if self.balance >= amount:
            another_budget.ledger.append({"amount": amount, "description": "Transfer from " + self.name})
            another_budget.balance += amount
            self.withdrawAmount += amount
            self.balance -= amount
            self.ledger.append({"amount": amount * -1, "description": "Transfer to " + another_budget.name})

            return True
        else:
            return False

    def check_funds(self, amount):
        if amount > self.balance:
            return False
        else:
            return True

    def __str__(self):
        fullDescribe = self.name
        while len(fullDescribe) != 30:
            fullDescribe = "*" + fullDescribe + "*"

        fullDescribe += "\n"

        for i in range(len(self.ledger)):
            self.ledger[i]["amount"] = str(round(self.ledger[i]["amount"], 2))
            if not str(self.ledger[i]["amount"]).__contains__("."):
                self.ledger[i]["amount"] = self.ledger[i]["amount"] + ".00"

        for i in self.ledger:
            description = i["description"]
            amount = i["amount"]

            if len(description) > 23:
                description = description[0:23]

            while len(description) < 23:
                description += " "

            while len(amount) < 7:
                amount = " " + amount

            fullDescribe += description + amount + "\n"

        fullDescribe += "Total: " + str(self.balance)
        return fullDescribe
    pass

def create_spend_chart(categories):
    spendBar = "Percentage spent by category\n"
    sumWithdraw = 0
    quanities = []
    categoriesName = []
    categoriesLength = []

    for i in categories:
        sumWithdraw += i.withdrawAmount
        quanities.append(i.withdrawAmount)
        categoriesName.append(i.name)
        categoriesLength.append(len(i.name))

    percentages = []
    for i in quanities:
        percentages.append(math.floor(i/sumWithdraw*10))

    for i in range(100, -10, -10):
        numberString = str(i)

        while len(numberString) != 3:
            numberString = " " + numberString

        numberString+="|"

        for j in range(len(percentages)):
           if percentages[j] *10 >= i and i != 0 and not numberString.__contains__("o"):
                numberString += (j*3*" ") + " o "
           elif percentages[j] *10 >= i:
               numberString += " o "

        while len(numberString) != (5 + len(percentages) * 3):
            numberString += " "

        spendBar += (numberString + "\n")

    spendBar += "    " + "----------" + "\n"

    for i in range(max(categoriesLength)):
        baseLine = "    "
        baseList = []
        for j in range(len(categoriesName)):
           try:
                baseList.append(categoriesName[j][i])
           except IndexError:
               baseList.append(" ")
               continue

        for j in baseList:
            baseLine += " " + j + " "

        baseLine += " "

        if i != (max(categoriesLength)):
            spendBar += baseLine + "\n"

    final = list(spendBar)
    final.pop()
    return "".join(final)

food = Category("Food")
entertainment = Category("Entertainment")
business = Category("Business")
food.deposit(900, "deposit")
entertainment.deposit(900, "deposit")
business.deposit(900, "deposit")

food.withdraw(105.55)
entertainment.withdraw(33.40)
business.withdraw(10.99)

print(food)

create_spend_chart([business, food, entertainment])