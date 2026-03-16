package ru.vasko1300.BasicModules;

public class K1_4_1_BoxVolumeCalculator_1 {
    int width;
    int height;
    int depth;

    public K1_4_1_BoxVolumeCalculator_1(){ //Объявление конструктора вне методов
        width = 10;
        height = 20;
        depth = 30;
    }
    public static void main(String[] args) {
        K1_4_1_BoxVolumeCalculator_1 newBox = new K1_4_1_BoxVolumeCalculator_1(); //Вызов конструктора - создает объект класса (создает экземпляр конкретной коробки с заданными параментрами)

        int volume = newBox.getVolume();

        System.out.println("The volume of the box: " + volume);
    }
    int getVolume(){
        return (width * height * depth);
    }
}
