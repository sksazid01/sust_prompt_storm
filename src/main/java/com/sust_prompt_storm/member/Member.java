package com.sust_prompt_storm.member;

/**
 * Simple in-memory domain model for a library member.
 */
public record Member(long memberId, String name, int age, boolean hasBorrowed) {}
