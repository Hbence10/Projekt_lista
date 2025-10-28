import re

def arithmetic_arranger(problems, show_answers=False):
    fullProblem = ""
    operations = []

    for i in range(len(problems)):
        if problems[i].__contains__("+"):
            operations.append(problems[i][problems[i].index("+")])
        elif problems[i].__contains__("-"):
            operations.append(problems[i][problems[i].index("-")])
        elif problems[i].__contains__("*"):
            operations.append(problems[i][problems[i].index("*")])
        elif problems[i].__contains__("/"):
            operations.append(problems[i][problems[i].index("/")])

    for i in range(len(problems)):
        fullProblem += problems[i]

    if(len(problems) > 5):
        return "Error: Too many problems."

    if operations.__contains__("*") or operations.__contains__("/"):
        return "Error: Operator must be '+' or '-'."

    firstRow = []
    secondRow = []

    firstRowLength = []
    secondRowLength = []

    for i in range(len(problems)):
        if(problems[i].__contains__("+")):
            firstRow.append(problems[i][0: problems[i].index("+") - 1])
            secondRow.append(problems[i][problems[i].index("+") +2 :])
        else:
            firstRow.append(problems[i][0: problems[i].index("-") - 1])
            secondRow.append(problems[i][problems[i].index("-") + 2:])

    for i in range(len(firstRow)):
        if len(firstRow[i]) > 4 or len(secondRow[i]) > 4:
            return "Error: Numbers cannot be more than four digits."

    if re.findall("[a-zA-Z]", fullProblem):
        return "Error: Numbers must only contain digits."

    for i in range(len(firstRow)):
        firstRowLength.append(len(firstRow[i]))
        secondRowLength.append(len(secondRow[i]))

    results = []

    if show_answers:
        for i in range(len(firstRow)):
            if operations[i] == "+":
                results.append(str(int(firstRow[i]) + int(secondRow[i])) )
            elif operations[i] == "-":
                results.append(str(int(firstRow[i]) - int(secondRow[i])))

    for i in range(len(firstRowLength)):
        if secondRowLength[i] >= firstRowLength[i]:
            secondRow[i] = operations[i] + " " + secondRow[i]
            while len(firstRow[i]) != len(secondRow[i]):
                firstRow[i] = " " + firstRow[i]
        else:
            firstRow[i] = "  " + firstRow[i]
            while len(secondRow[i]) != len(firstRow[i]):
                secondRow[i] = " " + secondRow[i]

    for i in range(len(secondRow)):
        if secondRow[i][0] == " ":
            secondRow[i] = secondRow[i].replace(secondRow[i][0], operations[i], 1)

    if show_answers:
        for i in range(len(results)):
            while len(results[i]) != len(secondRow[i]):
                results[i] = " " + results[i]

    firstRowText = ""
    secondRowText = ""
    thirdRowText = ""
    fourthrow = ""

    for i in range(len(firstRow)):
        firstRowText += firstRow[i]
        secondRowText += secondRow[i]
        thirdRowText += len(secondRow[i]) * "-"
        if(show_answers):
            fourthrow += results[i]
        if show_answers:
            if i < len(firstRow) -1:
                fourthrow += "    "

        if i < len(firstRow) -1:
            firstRowText += "    "
            secondRowText += "    "
            thirdRowText += "    "

    if show_answers:
        return firstRowText + "\n" + secondRowText + "\n" + thirdRowText + "\n" + fourthrow
    else:
        return firstRowText + "\n" + secondRowText + "\n" + thirdRowText

print(arithmetic_arranger(["32 + 8", "1 - 3801", "9999 + 9999", "523 - 49"], True))