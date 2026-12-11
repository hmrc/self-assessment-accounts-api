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

import api.utils.UnitSpec
import play.api.libs.json.*
import v4.retrieveItsaPenalties.model.response.RetrieveItsaPenaltiesFixture.lateSubmissionPenaltySummaryModel

class LateSubmissionPenaltySummarySpec extends UnitSpec {

  val downstreamJson: JsValue = Json.parse(
    """
      |{
      |  "activePenaltyPoints": 10,
      |  "inactivePenaltyPoints": 12,
      |  "pocAchievementDate": "2025-11-30",
      |  "regimeThreshold": 10,
      |  "penaltyChargeAmount": 684.25,
      |  "lspInformalStandover": true
      |}
    """.stripMargin
  )

  val mtdJson: JsValue = Json.parse(
    """
      |{
      |  "activePenaltyPoints": 10,
      |  "inactivePenaltyPoints": 12,
      |  "periodOfComplianceAchievement": "2025-11-30",
      |  "regimeThreshold": 10,
      |  "penaltyChargeAmount": 684.25,
      |  "penaltyChargeInformalStandover": true
      |}
    """.stripMargin
  )

  "LateSubmissionPenaltySummary" should {
    "successfully read from valid json" in {
      downstreamJson.as[LateSubmissionPenaltySummary] shouldBe lateSubmissionPenaltySummaryModel
    }

    "fail to read from invalid json" in {
      JsObject.empty.validate[LateSubmissionPenaltySummary] shouldBe a[JsError]
    }

    "successfully write to valid json" in {
      Json.toJson(lateSubmissionPenaltySummaryModel) shouldBe mtdJson
    }
  }

}
