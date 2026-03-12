package Quan.Ly.Sin.Vien.sinhviem.dto.response;


import Quan.Ly.Sin.Vien.sinhviem.dto.request.AddressDTO;
import Quan.Ly.Sin.Vien.sinhviem.util.Gender;
import Quan.Ly.Sin.Vien.sinhviem.util.UserStatus;
import lombok.Builder;
import lombok.Getter;


import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Builder
@Getter
public class UserDetailResponse implements Serializable {
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Date dateOfBirth;

    private Gender gender;

    private String username;

    private String type;

    private UserStatus status;

    private List<AddressDTO> addresses;
}
