package com.connect.active.repo;

import com.connect.active.entities.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    @Query(
            """
    select count(m)>0 from ChatGroup g join g.userMembers m\s
    where g.id_group = :groupId and m.email = :email
"""
    )
    boolean isMember(@Param("groupId") Long groupId, @Param("email") String email);
}
