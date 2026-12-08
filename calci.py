a=float(input())
b=float(input())
c=input()
if(c=='+'):
    print(int(a+b))
elif(c=='-'):
    print(int(a-b))
elif(c=='*'):
    print(int(a*b))
elif(c=='/'):
    print(round(a/b))
else:
    print("invalid argument")
