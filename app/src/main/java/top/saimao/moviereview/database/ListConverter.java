package top.saimao.moviereview.database;

import androidx.room.TypeConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListConverter {

    @TypeConverter
    public List<String> stringToList(String strings) {
        if (strings == null || strings.isEmpty()) return new ArrayList<>();
        return Arrays.asList(strings.split(","));
    }

    @TypeConverter
    public String listToString(List<String> stringList) {
        if (stringList == null || stringList.isEmpty()) return "";
        return String.join(",", stringList);
    }
}
