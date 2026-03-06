prices=[2,3,5,7,9,19]

min_price=prices[0]
max_profit=0

for i in prices:
    if i<min_price:
        min_price=i
    else:
        profit=i-min_price
        if profit>max_profit:
            max_profit=profit
print(max_profit)
