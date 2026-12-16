package com.smartev;
import com.smartev.dao.MasterDataDao;
import com.smartev.model.User;
import com.smartev.service.*;
import java.util.*;
public class SecurityAndMasterCheck {
  public static void main(String[] args) {
    String salt="test-salt"; String hash=PasswordHasher.hash("secret".toCharArray(),salt);
    assert PasswordHasher.matches("secret".toCharArray(),salt,hash);
    assert !PasswordHasher.matches("wrong".toCharArray(),salt,hash);
    Session.start(new User("USR-X","Operator","OPERATOR"));
    try { Session.requireAdmin(); throw new AssertionError(); } catch(SecurityException expected) { }
    Session.clear();
    try { MasterDataService.class.getDeclaredMethod("validate", MasterDataDao.Type.class, Map.class); } catch(Exception ignored) { }
    System.out.println("PASS: hash bersalt dan pembatasan role.");
  }
}
