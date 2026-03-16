package ru.vasko1300.BasicModules;

public class K1_4_1_BoxVolumeCalculator_3 {
    int width;
    int height;
    int depth;

    public K1_4_1_BoxVolumeCalculator_3(){}
    public static void main(String[] args) {
        K1_4_1_BoxVolumeCalculator_3 catBox = new K1_4_1_BoxVolumeCalculator_3();
        //catBox.width = 100;
        //catBox.height = 200;
        //catBox.depth = 300;
        catBox.setDim(101, 202, 303);

        System.out.println("The volume of the box: " + catBox.getVolume());
    }
    int getVolume(){
        return width * height * depth;
    }
    void setDim(int w, int h, int d) {
        width = w;
        height = h;
        depth = d;
    }
}
