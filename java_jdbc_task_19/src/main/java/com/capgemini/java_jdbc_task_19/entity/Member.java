package com.capgemini.java_jdbc_task_19.entity;

import java.util.Objects;

public class Member {

    private int id;
    private String name;
    private String membershipType;
    private double fee;

    public Member() {
    }

    public Member(int id, String name, String membershipType, double fee) {
        this.id = id;
        this.name = name;
        this.membershipType = membershipType;
        this.fee = fee;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fee, id, membershipType, name);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Member other = (Member) obj;

        return id == other.id &&
                Double.compare(other.fee, fee) == 0 &&
                Objects.equals(name, other.name) &&
                Objects.equals(membershipType, other.membershipType);
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nName: " + name +
                "\nMembership Type: " + membershipType +
                "\nFee: " + fee;
    }
}