//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

package com.uas.project.observer;
import com.uas.project.user.User;

public interface Observer {
    void update(String url, User user);
}
