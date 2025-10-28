import math

def add_time(start, plusTime,  day = ""):
    timeOfDay = start[len(start) - 2:]
    daysOfWeek = ["monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday"]
    day = day.lower()

    if(start == "12:00" and timeOfDay == "PM"):
        timeOfDay = "AM"

    if(plusTime == "24:00" and day == ""):
        return start + " (next day)"
    elif plusTime == "24:00" and day != "":
        return start + ", " + daysOfWeek[daysOfWeek.index(day) +1].capitalize()  + " (next day)"

    plusday = 0;
    startDefaultHour = int(start[0:start.index(":")])
    startDefaultMinute = int(start[start.index(":") +1 :start.index(" ")])

    minuteSum = (startDefaultHour * 60) + startDefaultMinute
    plustTimeSplit = plusTime.split(":")

    plusTimeHour = int(plustTimeSplit[0])
    plusTimeMinute = int(plustTimeSplit[1])

    if plusTimeHour >= 24:
        while plusTimeHour >= 24:
            plusday += 1
            plusTimeHour -= 24

    minuteSum += ((plusTimeHour * 60) + plusTimeMinute)
    newMinute = minuteSum % 60

    newHour = math.floor(minuteSum / 60)

    if newHour > 12 and timeOfDay == "AM":
        newHour -= 12
        timeOfDay = "PM"
    elif newHour >= 12 and timeOfDay == "PM":
        if (newHour > 12):
            newHour -= 12
        timeOfDay = "AM"
        plusday += 1

    if len(str(newMinute)) == 1:
        newMinute = str(0) + str(newMinute)

    if timeOfDay == "PM" and newHour == 12:
        timeOfDay = "AM"
    elif timeOfDay == "AM" and newHour == 12:
        timeOfDay = "PM"

    if timeOfDay == "PM" and plusday == 2 :
        timeOfDay = "AM"

    if (day == "" and plusday == 0):
        return  str(newHour) + ":" + str(newMinute) + " " + timeOfDay
    elif (plusday == 1 and day == ""):
        return str(newHour) + ":" + str(newMinute) + " " + timeOfDay + " " + "(next day)"
    elif (plusday > 1 and day == ""):
        return str(newHour) + ":" + str(newMinute) + " " + timeOfDay + " " + "(" +  str(plusday) + " days later)"
    elif (day != "" and plusday == 0):
        return str(newHour) + ":" + str(newMinute) + " " + timeOfDay + ", " + day.capitalize()
    elif day != "" and plusday>len(daysOfWeek):
        return str(newHour) + ":" + str(newMinute) + " " + timeOfDay + ", " + daysOfWeek[len(daysOfWeek)%7].capitalize()+ " " + "(" +  str(plusday) + " days later)"
    elif day != "" and plusday<len(daysOfWeek):
        return str(newHour) + ":" + str(newMinute) + " " + timeOfDay + ", " + daysOfWeek[daysOfWeek.index(day) + plusday].capitalize()+ " " + "(" +  str(plusday) + " days later)"

print(add_time('11:59 PM', '24:05'))

