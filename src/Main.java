//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//Ex1 variables
byte getMinAge(){
    return 18;
}
byte getCurrentAge(){
    return 17;
} //Переменная, использующаяся в заданиях 1,3,4,5
//Ex2 variables
byte getMinTemp(){
    return 5;
}
byte getCurrentTemp(){
    return 7;
}
//Ex3 variables
byte getMaxSpeed(){
    return 60;
}
byte getCurrentSeed(){
    return 70;
}
//Ex4 variabless
byte[] getKindergardenAgeRange(){
    return new byte[]{2,6};
}
byte[] getScoolAgeRange() { return new byte[]{7, 17}; }
byte[] getUniversityAgeRange() {return new byte[]{18, 24}; }
byte getWorkAgeRange(){ return 24; }
//Ex5 variables
byte getAttractionsMinAgeRange(){ return 5; }
byte[] getAttractionsMiddleAgeRange(){ return new byte[]{5, 14}; }
byte getAttractionsAdultAgeRange(){ return  14; }
//Ex6 variables
byte getTotalCapasityOfCarriage(){ return 102; }
byte getSittingCapasityOfCarriage(){ return 60; }
byte getPassengeesCount(){ return 80; }
//Ex7 variables
int getOne(){ return new Random().nextInt(); }
int getTwo(){ return new Random().nextInt(); }
int getThree(){ return new Random().nextInt(); }
int[] getArr(){ return new int[]{getOne(), getTwo(), getThree()}; }
void main() {
    //Ex1
    IO.println("Ex1\n\r");
    if(getCurrentAge() < getMinAge()){
        IO.println("Человек еще не совершеннолетний(я)");
    }else{
        IO.println("Человек совершеннолетний(я)\n\r");
    }
    //Ex2
    IO.println("Ex2\n\r");
    if(getCurrentTemp() < getMinTemp()){
        IO.println("Сегодня холодно, надень шапку");
    }else{
        IO.println("Сегодня тепло, можно идти без шапки\n\r");
    }
    //Ex3
    IO.println("Ex3\n\r");
    if(getCurrentSeed() > getMaxSpeed()){
        IO.println("Внимание! Скорость превышена!");
    }else if(getCurrentSeed() <= getMaxSpeed()){
        IO.println("Скорость не превышена, прододжайте движение\n\r");
    }
    //Ex4
    IO.println("Ex4\n\r");
    if(getCurrentAge() < getKindergardenAgeRange()[0]) {
        IO.println("Ребенок отдыхает дома, спит до обеда и вообще чилит");
    }else if(getCurrentAge() >= getKindergardenAgeRange()[0] && getCurrentAge() <= getKindergardenAgeRange()[1]){
        IO.println("Ребенку пора в детский сад.");
    }else if(getCurrentAge() >= getScoolAgeRange()[0] && getCurrentAge() <= getScoolAgeRange()[1]){
        IO.println("Ребенку пора идти в школу");
    }else if(getCurrentAge() >= getUniversityAgeRange()[0] && getCurrentAge() <= getUniversityAgeRange()[1]){
        IO.println("Ребенку пора в институт");
    }else if(getCurrentAge() > getWorkAgeRange()){
        IO.println("Ребенку пора на завод\n\r");
    }
    //Ex5
    IO.println("Ex5\n\r");
    if(getCurrentAge() < getAttractionsMinAgeRange()){
        IO.println("Ребенку еще рано кататься на аттракционах");
    }else if(getCurrentAge() >= getAttractionsMiddleAgeRange()[0] && getCurrentAge() <= getAttractionsMiddleAgeRange()[1]){
        IO.println("Ребенок может кататься на аттракционах в сопровождении взрослых");
    }else if(getCurrentAge() >= getAttractionsAdultAgeRange()){
        IO.println("Ребенок может кататься на аттракционах без сопроваждения взрослых\n\r");
    }
    //Ex6
    IO.println("Ex6\n\r");
    if(getPassengeesCount() < getSittingCapasityOfCarriage()){
        IO.println(String.format("Свободных сидячих мест: %d\n\rВсего свободных мест(сидячих и стоячих): %d", getSittingCapasityOfCarriage() - getPassengeesCount(), getTotalCapasityOfCarriage() - getPassengeesCount()));
    }else if(getPassengeesCount() >= getSittingCapasityOfCarriage() && getPassengeesCount() < getTotalCapasityOfCarriage()){
        IO.println(String.format("Свободных сидячих мест: 0\n\rВсего свободных мест(сидячих и стоячих): %d", getTotalCapasityOfCarriage() - getPassengeesCount()));
    }else{
        IO.println("Свободных мест нет\n\r");
    }
    //Ex7
    IO.println("Ex7\n\r");
    IO.println(String.format("Максимальное число из %d это %d", getArr().length, findMaxIntFromArr((getArr()))));
}

public int findMaxIntFromArr(int[] arr){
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


