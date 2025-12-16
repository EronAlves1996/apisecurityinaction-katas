package com.eronalves.apisecurityinaction.bearer;

import java.time.Instant;

public record User(String id, Instant expiredAt) {

}
