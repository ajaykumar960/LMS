package com.LMS.Lib.Management.Syetem.repository;

import com.LMS.Lib.Management.Syetem.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
}
