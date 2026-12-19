

package com.uas.project.observer;
import com.uas.project.user.User;

public interface Observer {
    void update(String url, User user);
}
