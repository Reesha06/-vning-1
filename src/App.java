void main()
{
Random random = new Random();
int tal = random.nextInt(10)+1;

int[] array= new int[3];

for(int i=0 ;i<array.length;i++)
{
IO.println("Du ska gissa ett tal 1-10, \n Du har bara 3 försök.");
array[i]= Integer.parseInt(IO.readln());

if(array[i] <tal)
{
    IO.println("Du gissade för lågt");
}

else if(array [i]> tal)
{
    IO.println("Du gissade för högt");
}

else
{
    IO.println("Du har helt rätt, GRATTIS");
    break; 

}

}
}



























