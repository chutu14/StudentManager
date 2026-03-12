package Quan.Ly.Sin.Vien.sinhviem.service.impl;


import Quan.Ly.Sin.Vien.sinhviem.configuration.Translator;
import Quan.Ly.Sin.Vien.sinhviem.dto.request.AddressDTO;
import Quan.Ly.Sin.Vien.sinhviem.dto.request.UserRequestDTO;
import Quan.Ly.Sin.Vien.sinhviem.dto.response.PageResponse;
import Quan.Ly.Sin.Vien.sinhviem.dto.response.UserDetailResponse;
import Quan.Ly.Sin.Vien.sinhviem.exception.ResourceNotFoundException;
import Quan.Ly.Sin.Vien.sinhviem.model.Address;
import Quan.Ly.Sin.Vien.sinhviem.model.User;
import Quan.Ly.Sin.Vien.sinhviem.repository.UserRepository;
import Quan.Ly.Sin.Vien.sinhviem.service.UserService;
import Quan.Ly.Sin.Vien.sinhviem.util.UserStatus;
import Quan.Ly.Sin.Vien.sinhviem.util.UserType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
@CrossOrigin(origins = "http://localhost:5174")
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    /**
     * Save new user to DB
     *
     * @param request
     * @return userId
     */
    @Override
    @Transactional
    public long saveUser(UserRequestDTO request) {
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .phone(request.getPhone())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(request.getPassword())
                .status(request.getStatus())
                .type(UserType.valueOf(request.getType().toUpperCase()))
                .addresses(new HashSet<>()) // Khởi tạo set trống
                .build();


        if (request.getAddresses() != null) {
            request.getAddresses().forEach(a -> {
                Address address = Address.builder()
                        .apartmentNumber(a.getApartmentNumber())
                        .floor(a.getFloor())
                        .building(a.getBuilding())
                        .streetNumber(a.getStreetNumber())
                        .street(a.getStreet())
                        .city(a.getCity())
                        .country(a.getCountry())
                        .addressType(a.getAddressType())
                        .build();
                user.saveAddress(address);
            });
        }

        userRepository.save(user);
        log.info("User has added successfully, userId={}", user.getId());
        return user.getId();
    }

    @Override
    @Transactional
    public void updateUser(long userId, UserRequestDTO request) {
        User user = getUserById(userId);
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setGender(request.getGender());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setStatus(request.getStatus());
        user.setType(UserType.valueOf(request.getType().toUpperCase()));

        user.getAddresses().clear();
        request.getAddresses().forEach(a -> user.saveAddress(Address.builder()
                .apartmentNumber(a.getApartmentNumber())
                .floor(a.getFloor())
                .building(a.getBuilding())
                .streetNumber(a.getStreetNumber())
                .street(a.getStreet())
                .city(a.getCity())
                .country(a.getCountry())
                .addressType(a.getAddressType())
                .build()));

        userRepository.save(user);
    }

    /**
     * Change status of user by userId
     *
     * @param userId
     * @param status
     */
    @Override
    public void changeStatus(long userId, UserStatus status) {
        User user = getUserById(userId);
        user.setStatus(status);
        userRepository.save(user);

        log.info("User status has changed successfully, userId={}", userId);
    }

    /**
     * Delete user by userId
     *
     * @param userId
     */
    @Override
    public void deleteUser(long userId) {
        userRepository.deleteById(userId);
        log.info("User has deleted permanent successfully, userId={}", userId);
    }

    /**
     * Get user detail by userId
     *
     * @param userId
     * @return
     */
    @Override
    public UserDetailResponse getUser(long userId) {
        User user = getUserById(userId);
        return UserDetailResponse.builder()
                .id(userId)
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .dateOfBirth(user.getDateOfBirth())
                .gender(user.getGender())
                .phone(user.getPhone())
                .email(user.getEmail())
                .username(user.getUsername())
                .status(user.getStatus())
                .type(user.getType() != null ? user.getType().name() : "USER")
                .build();
    }

    /**
     * Get all user per pageNo and pageSize
     * phan trang
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Override
    public PageResponse getAllUsers(int pageNo, int pageSize) {
        // Phân trang
        Page<User> page = userRepository.findAll(PageRequest.of(pageNo, pageSize));

        // Chuyển thành list và kiểm tra null an toàn
        List<UserDetailResponse> list = page.stream().map(user -> UserDetailResponse.builder()
                        .id(user.getId())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .email(user.getEmail())
                        .phone(user.getPhone())
                        .dateOfBirth(user.getDateOfBirth())
                        .gender(user.getGender())
                        .username(user.getUsername())
                        .status(user.getStatus())
                        .type(user.getType() != null ? user.getType().name() : "USER")
                        .build())
                .toList();

        return PageResponse.builder()
                .pageNo(pageNo)
                .pageSize(pageSize)
                .totalPage(page.getTotalPages())
                .items(list)
                .build();
    }
    /**
     * Get user by userId
     *
     * @param userId
     * @return User
     */
    private User getUserById(long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException(Translator.toLocale("user.not.found")));
    }

    /**
     * Covert Set<AddressDTO> to Set<Address>
     *
     * @param addresses
     * @return Set<Address>
     */
    private Set<Address> convertToAddress(Set<AddressDTO> addresses) {
        Set<Address> result = new HashSet<>();
        addresses.forEach(a ->
                result.add(Address.builder()
                        .apartmentNumber(a.getApartmentNumber())
                        .floor(a.getFloor())
                        .building(a.getBuilding())
                        .streetNumber(a.getStreetNumber())
                        .street(a.getStreet())
                        .city(a.getCity())
                        .country(a.getCountry())
                        .addressType(a.getAddressType())
                        .build())
        );
        return result;
    }

    private UserDetailResponse mapToResponse(User user) {
        return UserDetailResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .dateOfBirth(user.getDateOfBirth())
                .gender(user.getGender())
                .username(user.getUsername())
                .type(user.getType() != null ? user.getType().name() : "USER")
                .status(user.getStatus() != null ? user.getStatus() : UserStatus.ACTIVE)
                .build();
    }
}
