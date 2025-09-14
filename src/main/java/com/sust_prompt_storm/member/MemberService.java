package com.sust_prompt_storm.member;

import com.sust_prompt_storm.member.dto.MemberRequest;
import com.sust_prompt_storm.member.dto.MemberResponse;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MemberService {

    private final Map<Long, Member> members = new ConcurrentHashMap<>();

    public MemberResponse createMember(MemberRequest request) {
        long id = request.member_id();
        if (members.containsKey(id)) {
            throw new DuplicateMemberException("Member with id " + id + " already exists");
        }
        Member member = new Member(id, request.name(), request.age(), false);
        members.put(id, member);
        return new MemberResponse(member.memberId(), member.name(), member.age(), member.hasBorrowed());
    }

    public MemberResponse getMember(long id) {
        Member member = members.get(id);
        if (member == null) {
            throw new MemberNotFoundException("member with id: " + id + " was not found");
        }
        return new MemberResponse(member.memberId(), member.name(), member.age(), member.hasBorrowed());
    }
}
