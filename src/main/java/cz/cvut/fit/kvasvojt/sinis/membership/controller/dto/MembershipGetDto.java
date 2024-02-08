package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import lombok.Data;

import java.util.Date;

@Data
public class MembershipGetDto  {

    private Date createdAt ;
    private MembershipTypeGetDto membershipType;

    private MemberGetDto member;

    private SemesterGetDto semester;

     private CreatedDeletedGetDto paymentMembershipForgiveness;
}
