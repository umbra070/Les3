//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//Ex1 variables
byte GetMinAge(){
    return 18;
}
byte GetCurrentAge(){
    return 17;
} //Переменная, использующаяся в заданиях 1,3,4,5
//Ex2 variables
byte GetMinTemp(){
    return 5;
}
byte GetCurrentTemp(){
    return 7;
}
//Ex3 variables
byte GetMaxSpeed(){
    return 60;
}
byte GetCurrentSeed(){
    return 70;
}
//Ex4 variables
byte[] GetKindergardenAgeRange(){
    return new byte[]{2,6};
}
byte[] GetScoolAgeRange() { return new byte[]{7, 17}; }
byte[] GetUniversityAgeRange() {return new byte[]{18, 24}; }
byte GetWorkAgeRange(){ return 24; }
//Ex5 variables
byte GetAttractionsMinAgeRange(){ return 5; }
byte[] GetAttractionsMiddleAgeRange(){ return new byte[]{5, 14}; }
byte GetAttractionsAdultAgeRange(){ return  14; }
//Ex6 variables
byte GetTotalCapasityOfCarriage(){ return 102; }
byte GetSittingCapasityOfCarriage(){ return 60; }
byte GetPassengeesCount(){ return 80; }
//Ex7 variables
int GetOne(){ return new Random().nextInt(); }
int GetTwo(){ return new Random().nextInt(); }
int GetThree(){ return new Random().nextInt(); }
int[] GetArr(){ return new int[]{GetOne(), GetTwo(), GetThree()}; }
void main() {
    //Ex1
    IO.println("Ex1\n\r");
    if(GetCurrentAge() < GetMinAge()){
        IO.println("Человек еще не совершеннолетний(я)");
    }else{
        IO.println("Человек совершеннолетний(я)\n\r");
    }
    //Ex2
    IO.println("Ex2\n\r");
    if(GetCurrentTemp() < GetMinTemp()){
        IO.println("Сегодня холодно, надень шапку");
    }else{
        IO.println("Сегодня тепло, можно идти без шапки\n\r");
    }
    //Ex3
    IO.println("Ex3\n\r");
    if(GetCurrentSeed() > GetMaxSpeed()){
        IO.println("Внимание! Скорость превышена!");
    }else{
        IO.println("Скорость не превышена, прододжайте движение\n\r");
    }
    //Ex4
    IO.println("Ex4\n\r");
    if(GetCurrentAge() >= GetKindergardenAgeRange()[0] && GetCurrentAge() <= GetKindergardenAgeRange()[1]){
        IO.println("Ребенку пора в детский сад.");
    }else if(GetCurrentAge() >= GetScoolAgeRange()[0] && GetCurrentAge() <= GetScoolAgeRange()[1]){
        IO.println("Ребенку пора идти в школу");
    }else if(GetCurrentAge() >= GetUniversityAgeRange()[0] && GetCurrentAge() <= GetUniversityAgeRange()[1]){
        IO.println("Ребенку пора в институт");
    }else if(GetCurrentAge() > GetWorkAgeRange()){
        IO.println("Ребенку пора на завод\n\r");
    }
    //Ex5
    IO.println("Ex5\n\r");
    if(GetCurrentAge() < GetAttractionsMinAgeRange()){
        IO.println("Ребенку еще рано кататься на аттракционах");
    }else if(GetCurrentAge() >= GetAttractionsMiddleAgeRange()[0] && GetCurrentAge() <= GetAttractionsMiddleAgeRange()[1]){
        IO.println("Ребенок может кататься на аттракционах в сопровождении взрослых");
    }else if(GetCurrentAge() >= GetAttractionsAdultAgeRange()){
        IO.println("Ребенок может кататься на аттракционах без сопроваждения взрослых\n\r");
    }
    //Ex6
    IO.println("Ex6\n\r");
    if(GetPassengeesCount() < GetSittingCapasityOfCarriage()){
        IO.println(String.format("Свободных сидячих мест: %d\n\rВсего свободных мест(сидячих и стоячих): %d", GetSittingCapasityOfCarriage() - GetPassengeesCount(), GetTotalCapasityOfCarriage() - GetPassengeesCount()));
    }else if(GetPassengeesCount() >= GetSittingCapasityOfCarriage() && GetPassengeesCount() < GetTotalCapasityOfCarriage()){
        IO.println(String.format("Свободных сидячих мест: 0\n\rВсего свободных мест(сидячих и стоячих): %d", GetTotalCapasityOfCarriage() - GetPassengeesCount()));
    }else{
        IO.println("Свободных мест нет\n\r");
    }
    //Ex7
    IO.println("Ex7\n\r");
    IO.println(String.format("Максимальное число из %d это %d", GetArr().length, FindMaxIntFromArr((GetArr()))));
}

public int FindMaxIntFromArr(int[] arr){
    int[] tempArr = arr.clone();
    int maxInt = Integer.MIN_VALUE;
    for(int i:arr){
        IO.println(i);
        for(int x:tempArr){
            if(i > x){
                if(i > maxInt){
                    maxInt = i;
                }
            }
            else if(i < x){
                if(x > maxInt){
                    maxInt = x;
                }
            }
        }
    }
    return maxInt;
}


