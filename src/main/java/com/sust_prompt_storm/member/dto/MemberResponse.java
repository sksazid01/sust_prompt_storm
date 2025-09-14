package com.sust_prompt_storm.member.dto;

/**
 * Outgoing response body after creating a member.
 */
public record MemberResponse(Long member_id, String name, int age, boolean has_borrowed) {}
