import time
Set_an_alarm = input("What do you want to set an alarm for: ")
hours = int(input("hours: "))
minutes = int(input("Minutes: "))
seconds = int(input("Seconds: "))

total_seconds = hours*3600 + minutes*60 + seconds
while total_seconds > 0:
    h = total_seconds / 3600
    m = (total_seconds % 3600) / 60
    s = total_seconds % 60
    print(f"{Set_an_alarm} + str({h:2d}: {m:2d}:{s:2d})")
    time.sleep(1)
    total_seconds -= 1
print("Times Up!")

    
