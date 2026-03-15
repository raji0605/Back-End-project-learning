package patterns;

class BankDetails{
void main(){
int ch = Integer.parseInt(IO.readln());
if(ch == 1){
int initialB = Integer.parseInt(IO.readln());
int dAmount = Integer.parseInt(IO.readln());
int withdraw = Integer.parseInt(IO.readln());
BankAccount b = new savingA();
b.withDraw(withdraw);
}
else {
int initialB = Integer.parseInt(IO.readln());
int dAmount = Integer.parseInt(IO.readln());

int withdraw = Integer.parseInt(IO.readln());
BankAccount b = new currentA();
b.withDraw(withdraw);
}
}
}
class BankAccount{
double initialB;
double withdraw;
double depositA;
double finalB;
public double deposit(double withdraw){
return initialB + this.depositA ;
}
public double withDraw(double withdraw){
return initialB - this.withdraw;
}
public double getBalance(double finalB){
return initialB - withdraw + depositA;
}
}
class savingA extends BankAccount{
public double withDraw(double withdraw){
if(super.withdraw>=10000){
super.initialB = (super.initialB) - 100;
}
if(super.withdraw>super.initialB){
IO.println("Withdrawal limit exceeded (Saving Account)");
}
return initialB;
}
}
class currentA extends BankAccount{
public double withDraw(double withdraw){
if(super.withdraw >1000){
super.initialB = (super.initialB) - 100;
}
return initialB;

}
}

