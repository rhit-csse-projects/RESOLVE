package edu.clemson.rsrg.nProver.utilities.theorems;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

public class MCoveringDispenser {

    private ArrayList<Boolean[]> sources_Covered  = new ArrayList<>();
    private ArrayList<ArrayList<Boolean>> subsequently_Coverable_Sources  = new ArrayList<>();//could be 1D
    private ArrayList<ArrayList<Boolean>> prior_Covered_Sources  = new ArrayList<>();

    private HashMap<String, Integer> blockerArray = new HashMap<String, Integer>();
    private HashMap<String, Integer> sourceArray = new HashMap<String, Integer>();

    private int currentBlocker = 0;
    private int lastBlocker = 0;

    private boolean blockerForming = false;
    private boolean dispensing = false;

    private int lastSource = 0;


    public int Acknlg_Src_Desig(String srcDesig) {
        //check if we are in the middle of dispensing or forming a blocker, if so return -1
        if (dispensing || blockerForming) {
            return -1;
        }

        //increment the last source index
        lastSource++;

        //check if the source designation is already in the source array, if not add it and return the last source index
        if(!sourceArray.containsKey(srcDesig)){
            sourceArray.put(srcDesig, lastSource);
            return lastSource;
        }
        else{
            return -1;
        }
    }

    public int Insert_B_Desig(String bDesig) {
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
            sources_Covered.add(new Boolean[lastSource]);//hopfully

            return currentBlocker;
        }
        else{
            return -1;
        }
    }

    public int Insert_Src_Desig(String srcDesig) {
        //check if we are in the middle of dispensing or not forming a blocker, if so return -1
        if (!blockerForming || dispensing) {
            return -1;
        }

        //check if the source designation is already in the source array, if so add it to the sources covered for the current blocker and return the source index
        if(sourceArray.containsKey(srcDesig)){
            int sourceIndex = sourceArray.get(srcDesig);
            sources_Covered.get(currentBlocker)[sourceIndex] = true;

            return sourceIndex;
        }
        else{
            return  -1;
        }
    }
    public int Add_Next_Blkr() {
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
    public ArrayList<ArrayList<String>> Form_Covering_Set(){
        //check if we are in the middle of dispensing or forming a blocker, if so return null
        if(dispensing || blockerForming){
            return null;
        }
        dispensing = true;
        return null;
    }
    //TODO: Implement
    private void prepareToSearch() {
        return;
    }


}
