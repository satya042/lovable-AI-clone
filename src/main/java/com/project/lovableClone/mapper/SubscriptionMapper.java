package com.project.lovableClone.mapper;


import com.project.lovableClone.dto.subscription.PlanResponse;
import com.project.lovableClone.dto.subscription.SubscriptionResponse;
import com.project.lovableClone.entity.Plan;
import com.project.lovableClone.entity.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {

    SubscriptionResponse toSubscriptionResponse(Subscription subscription);

    PlanResponse toPlanResponse(Plan plan);
}
