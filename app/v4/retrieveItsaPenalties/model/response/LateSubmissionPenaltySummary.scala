/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package v4.retrieveItsaPenalties.model.response

import play.api.libs.functional.syntax.*
import play.api.libs.json.*

case class LateSubmissionPenaltySummary(
    activePenaltyPoints: Int,
    inactivePenaltyPoints: Int,
    periodOfComplianceAchievement: Option[String],
    regimeThreshold: Int,
    penaltyChargeAmount: BigDecimal,
    penaltyChargeInformalStandover: Option[Boolean]
)

object LateSubmissionPenaltySummary {

  implicit val reads: Reads[LateSubmissionPenaltySummary] = (
    (JsPath \ "activePenaltyPoints").read[Int] and
      (JsPath \ "inactivePenaltyPoints").read[Int] and
      (JsPath \ "pocAchievementDate").readNullable[String] and
      (JsPath \ "regimeThreshold").read[Int] and
      (JsPath \ "penaltyChargeAmount").read[BigDecimal] and
      (JsPath \ "lspInformalStandover").readNullable[Boolean]
  )(LateSubmissionPenaltySummary.apply)

  implicit val writes: OWrites[LateSubmissionPenaltySummary] = Json.writes[LateSubmissionPenaltySummary]
}
