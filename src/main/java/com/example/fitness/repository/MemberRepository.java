package com.example.fitness.repository; 

import com.example.fitness.entity.Member;
import org.springframework.stereotype.Repository;

@Repository
public class MemberRepository extends CrudStore<Member> {}
