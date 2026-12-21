package software.ulpgc.katas.architecture.model;

import java.util.Arrays;

public record Series(int ... values){

    public Series put(int value){
        int[] newValues = Arrays.copyOf(values, values.length + 1);
        newValues[values.length] = value;
        return new Series(newValues);
    }

    public int first(){
        return values[0];
    }
    public int last(){
        return values[values.length-1];
    }
}
