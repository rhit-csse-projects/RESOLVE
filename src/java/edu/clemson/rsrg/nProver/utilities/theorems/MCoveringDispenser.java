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
        lastSource++;

        if(!sourceArray.containsKey(srcDesig)){
            sourceArray.put(srcDesig, lastSource);
            return lastSource;
        }
        else{
            return -1;
        }
    }

    public int Insert_B_Desig(String bDesig) {

        if (blockerForming) {
            return -1;
        }
        currentBlocker++;

        if(!blockerArray.containsKey(bDesig)){
            blockerArray.put(bDesig, currentBlocker);


            blockerForming = true;
            sources_Covered.add(new Boolean[lastSource]);//hopfully


            return currentBlocker;
        }
        else{
            return -1;
        }
    }

    public int Insert_Src_Desig(String srcDesig) {
        if (!blockerForming) {
            return -1;
        }
        if(sourceArray.containsKey(srcDesig)){
            int sourceIndex = sourceArray.get(srcDesig);
            sources_Covered.get(currentBlocker)[sourceIndex] = true;

            return sourceIndex;
        }
        else{
            return  -1;
        }
    }
    public void Add_Next_Blkr() {
        lastBlocker = currentBlocker;
        blockerForming = false;
    }

    //TODO: Implement, this should not be void
    public void Form_Covering_Set(){

    }
    //TODO: Implement
    private void prepareToSearch() {
        return;
    }


}
