package main

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

type MachineReading struct {
	Temperature      float64 `json:"temperature"`
	Vibration        float64 `json:"vibration"`
	TemperatureLimit float64 `json:"temperatureLimit"`
	VibrationLimit   float64 `json:"vibrationLimit"`
}

type EvaluationResponse struct {
	Status  string   `"json:"status"`
	Message string   `"json:"message"`
	Reasons []string `json:"reason"`
}

func evaluateMachine(reading MachineReading) EvaluationResponse {
	var reasons []string

	if reading.Temperature > reading.TemperatureLimit {
		reasons = append(reasons, "Temperature exceeds the limit")
	}

	if reading.Vibration > reading.VibrationLimit {
		reasons = append(reasons, "Vibration exceeds the limit")
	}

	if len(reasons) > 0 {
		return EvaluationResponse{
			Status:  "ABNORMAL",
			Message: "Machine are outside the limits",
			Reasons: reasons,
		}
	} else {
		return EvaluationResponse{
			Status:  "NORMAL",
			Message: "Machine is in safe Limits",
			Reasons: []string{},
		}
	}

}

func main() {
	router := gin.Default() //creatte an engine

	//create a route
	router.GET("/ping", func(c *gin.Context) {
		c.JSON(200, gin.H{
			"message": "pong",
		})

	})

	router.POST("/evaluate", func(c *gin.Context) {

		var reading MachineReading

		if err := c.ShouldBindJSON(&reading); err != nil {
			c.JSON(http.StatusBadRequest, gin.H{
				"message": "Invalid JSON",
			})
			return
		}

		result := evaluateMachine(reading)
		c.JSON(200, result)
	})

	router.Run(":8081")

}
