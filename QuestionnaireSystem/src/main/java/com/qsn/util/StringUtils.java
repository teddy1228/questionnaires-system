package com.qsn.util;

import net.sf.json.JSONArray;

import java.util.ArrayList;
import java.util.List;

public class StringUtils {

    /**
     * @param str
     * @return
     */
    public static List<String> String2List(String str) {
        Object[] objs = JSONArray.fromObject(str).toArray();
        List<String> strList = new ArrayList<>();
        for (Object obj : objs) {
            strList.add(obj.toString());
        }
        return strList;
    }

    /**
     * @param type
     * @return
     */
    public static String qsType2String(Integer type) {
        String name = null;
        if (type.equals(Constant.SELECT_RADIO)) name = "Single Choice";
        else if (type.equals(Constant.SELECT_MULTI)) name = "Multiple Choice";
        else if (type.equals(Constant.SELECT_DROP)) name = "Drop-down Choice";
        else if (type.equals(Constant.FILL_SINGLE)) name = "Single Line";
        else if (type.equals(Constant.FILL_MULTI)) name = "Multiple Line";
        else if (type.equals(Constant.FILL_REGION)) name = "Region";
        else if (type.equals(Constant.FILL_DATE)) name = "Date";
        else name = "Template";
        return name;
    }

}
