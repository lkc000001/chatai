package com.chatai.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.chatai.service.SkillRegistry;
import com.chatai.skill.NotificationSkill;
import com.chatai.skill.OrderSkill;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SkillRegistryImpl implements SkillRegistry {

    private final OrderSkill orderSkill;
    private final NotificationSkill notificationSkill;

    @Override
    public List<Object> loadTools(String agentCode) {

        // MVP 可先 hardcode
        if ("java-agent".equals(agentCode)) {
            return List.of(orderSkill);
        }

        if ("notification-agent".equals(agentCode)) {
            return List.of(notificationSkill);
        }

        return List.of();
    }
}
