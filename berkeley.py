def berkeley_algorithm(times):

    average = sum(times) / len(times)

    adjusted = []

    for t in times:
        adjusted.append(t - average)

    return adjusted


times = [10, 12, 11, 9]

result = berkeley_algorithm(times)

print("Adjusted Clock Times")

print(result)