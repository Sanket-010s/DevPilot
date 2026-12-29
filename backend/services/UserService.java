import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    public final UserRepositery UserRepositery;
    public final TextEncryptor textEncryptor;

@Transactional(readOnly = true)
    public User requiredById(UUId id){
        return userRepositery.findById(id).orElseThroe(()-> new IllegalArgumrntException("User Not Found"));
    }

    public String decryptAccessToken(User user){
        return tokenEncryption.decrypt(user.getAccessToken());
    }

    public static Long toLong(Object value){
        if(value instanceof Number number){
            return number.longValue();
        }
        return Long.parseLong(String.valueOf(value));
    }
}