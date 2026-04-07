with open("letters.txt", 'r') as file:
    str = file.read().strip()

a = [str[0]]
for i in range(len(str) - 1):
    c1 = str[i]
    c2 = a[-1]
    if not (c1.upper() == c2.upper() and c1 != c2):
        a.append(c1)
    else:
        a.pop()

print(len(a))