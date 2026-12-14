package edu.clemson.rsrg.nProver.utilities.theorems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class MCoveringDispenser {

    private ArrayList<ArrayList<Boolean>> Sources_Covered  = new ArrayList<>();
    private ArrayList<ArrayList<Boolean>> subsequently_Coverable_Sources  = new ArrayList<>();//could be 1D
    private ArrayList<ArrayList<Boolean>> prior_Covered_Sources  = new ArrayList<>();

    private HashMap<String, Integer> blockerArray = new HashMap<String, Integer>();
    private HashMap<String, Integer> sourceArray = new HashMap<String, Integer>();

    private int currentBlocker = 0;
    private int lastBlocker = 0;

    private boolean blockerForming = false;
    private boolean dispensing = false;

    private int lastSource = 0;


    //TODO: Implement
    public void Acknlg_Src_Desig(String srcDesig) {
        return;
    }

    //TODO: Implement
    public void Insert_B_Desig(String bDesig) {;
        return;
    }
    //TODO: Implement

    public void Insert_Src_Desig(String srcDesig) {
        return;
    }
    //TODO: Implement
    public void Add_Next_Blkr() {
        return;
    }
    //TODO: Implement, this should not be void
    public void Form_Covering_Set(){
        return;
    }





}
