package com.alquran.assudais.interfaces;

import com.alquran.assudais.models.SurahName;

import java.util.ArrayList;

public interface SelectSurahListener {
    void SurahSelected(ArrayList<SurahName> allSurahList, int pos);
}
