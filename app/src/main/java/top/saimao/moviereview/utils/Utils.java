package top.saimao.moviereview.utils;

import android.widget.ImageView;

import com.squareup.picasso.Picasso;

import java.io.File;

import okhttp3.internal.Util;
import top.saimao.moviereview.R;

/*
Static Class = All members are static
 */
public class Utils {

    private Utils() {
    }

    public static void loadImageFromStorage(String filePath, ImageView iv) {
        File imageFile = new File(filePath);
        if (imageFile.exists()) {
            Picasso.get()
                    .load(imageFile)
                    .placeholder(R.drawable.default_movie_poster)
                    .into(iv);
        } else {
            Picasso.get()
                    .load(R.drawable.default_movie_poster)
                    .into(iv);
        }
    }
}
