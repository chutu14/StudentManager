package Quan.Ly.Sin.Vien.sinhviem.service;


import Quan.Ly.Sin.Vien.sinhviem.dto.request.UserRequestDTO;
import Quan.Ly.Sin.Vien.sinhviem.dto.response.PageResponse;
import Quan.Ly.Sin.Vien.sinhviem.dto.response.UserDetailResponse;
import Quan.Ly.Sin.Vien.sinhviem.util.UserStatus;

public interface UserService {


    long saveUser(UserRequestDTO request);

    void updateUser(long userId, UserRequestDTO request);

    void changeStatus(long userId, UserStatus status);

    void deleteUser(long userId);

    UserDetailResponse getUser(long userId);

    PageResponse getAllUsers(int pageNo, int pageSize);
}
