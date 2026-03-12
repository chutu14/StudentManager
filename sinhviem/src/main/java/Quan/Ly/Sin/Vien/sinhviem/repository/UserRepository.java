package Quan.Ly.Sin.Vien.sinhviem.repository;

import Quan.Ly.Sin.Vien.sinhviem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 1. Lấy user theo username
    @Query(value = "SELECT * FROM tbl_user WHERE username = :username", nativeQuery = true)
    Optional<User> findByUsernameNative(@Param("username") String username);

    // 2. Lấy danh sách user theo trạng thái
    @Query(value = "SELECT * FROM tbl_user WHERE status = :status", nativeQuery = true)
    List<User> findAllByStatusNative(@Param("status") String status);

    // 3. Tìm kiếm user theo email và số điện thoại
    @Query(value = "SELECT * FROM tbl_user WHERE email = ?1 AND phone = ?2", nativeQuery = true)
    User findByEmailAndPhoneNative(String email, String phone);

    // 4. Update trạng thái user
    @Transactional
    @Modifying
    @Query(value = "UPDATE tbl_user SET status = :status WHERE id = :id", nativeQuery = true)
    void updateUserStatusNative(@Param("status") String status, @Param("id") Long id);

    // 5. Đếm số lượng user theo loại
    @Query(value = "SELECT COUNT(*) FROM tbl_user WHERE type = :type", nativeQuery = true)
    long countByTypeNative(@Param("type") String type);
}