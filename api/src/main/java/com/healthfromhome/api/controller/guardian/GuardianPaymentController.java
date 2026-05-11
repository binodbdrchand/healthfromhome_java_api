package com.healthfromhome.api.controller.guardian;

import com.healthfromhome.api.security.annotation.GuardianOnly;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/guardians")
@GuardianOnly
public class GuardianPaymentController {
}
