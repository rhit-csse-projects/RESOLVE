package edu.clemson.rsrg.nProver.utilities.theorems;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

public class MCoveringDispenser {

    private ArrayList<Boolean[]> sourcesCovered  = new ArrayList<>();
    private ArrayList<Boolean[]> subsequentlyCoverable_Sources  = new ArrayList<>();//could be 1D
    private ArrayList<Boolean[]> priorCoveredSources  = new ArrayList<>();

    private ArrayList<ArrayList<Integer>> overlappedPriorBlockerList  = new ArrayList<>();

    private HashMap<String, Integer> blockerArray = new HashMap<String, Integer>(); //repace string with a template parameter
    private HashMap<String, Integer> sourceArray = new HashMap<String, Integer>();


    //TODO: improve commented conventions
    //TODO: remove checks and rely on contract.
    //TODO: check bills specification and make code match.
    private int currentBlocker = 0;
    private int lastBlocker = 0;

    private boolean blockerForming = false;
    private boolean dispensing = false;

    private int lastSource = -1; //our source numbers when we create them will be 0,1,2,...,lastSource.


    public int acknowledgeSourceDesignator(String srcDesig) {//TODO: make void.
        //check if we are in the middle of dispensing or forming a blocker, if so return -1
        if (dispensing || blockerForming) {
            return -1;
        }

        //increment the last source index
        lastSource++;

        //check if the source designation is already in the source array, if not add it and return the last source index
        if(!sourceArray.containsKey(srcDesig)){//TODO: remove this if, it is covered by the contract.
            sourceArray.put(srcDesig, lastSource);
            return lastSource;
        }
        else{
            return -1;
        }
    }

    public int insertBlockerDesignator(String bDesig) {
        //check if we are in the middle of dispensing or forming a blocker, if so return -1
        if (blockerForming || dispensing) {
            return -1;
        }

        //increment the current blocker index
        currentBlocker++;

        //check if the blocker designation is already in the blocker array, if not add it and return the current blocker index
        if(!blockerArray.containsKey(bDesig)){
            blockerArray.put(bDesig, currentBlocker);

            //initialize the sources covered for this blocker and set the blocker forming flag to true
            blockerForming = true;
            sourcesCovered.add(new Boolean[lastSource]);//need to save blocker to temp array list then create 2d array.

            return currentBlocker;
        }
        else{
            return -1;
        }
    }

    public int insertSourceDesignator(String srcDesig) {
        //check if we are in the middle of dispensing or not forming a blocker, if so return -1
        if (!blockerForming || dispensing) {
            return -1;
        }

        //check if the source designation is already in the source array, if so add it to the sources covered for the current blocker and return the source index
        if(sourceArray.containsKey(srcDesig)){
            int sourceIndex = sourceArray.get(srcDesig);
            sourcesCovered.get(currentBlocker)[sourceIndex] = true;

            return sourceIndex;
        }
        else{
            return  -1;
        }
    }


    public int addNextBlocker() {
        //check if we are in the middle of dispensing or not forming a blocker, if so return -1
        if(dispensing || !blockerForming){
            return -1;
        }

        //prep for adding next blocker
        lastBlocker = currentBlocker;
        blockerForming = false;
        return lastBlocker;
    }

    //TODO: Implement, this should not be void
    public ArrayList<ArrayList<String>> formCoveringSet(){
        //check if we are in the middle of dispensing or forming a blocker, if so return null
        if(dispensing || blockerForming){
            return null;
        }
        dispensing = true;
        return null;
    }
    //TODO: Implement
    private void prepareToSearch() {

        for(int i = 0; i < lastSource; i++){
            boolean coveredSource = false;
            for(int j=lastBlocker; j<=0; j--){
                if(coveredSource){
                    if(sourcesCovered.get(i)[j]){
                        overlappedPriorBlockerList.get(j);
                    }
                }

            }


        }
    }


}
