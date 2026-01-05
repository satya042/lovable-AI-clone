package com.project.lovableClone.service;


import com.project.lovableClone.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
     List<PlanResponse> getAllActivePlans();
}
