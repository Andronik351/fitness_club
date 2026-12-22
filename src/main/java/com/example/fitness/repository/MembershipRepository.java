package com.example.fitness.repository; 

import com.example.fitness.entity.Membership;
import org.springframework.stereotype.Repository;

@Repository
public class MembershipRepository extends CrudStore<Membership> {}
