# -*- coding: utf-8 -*-

from odoo import models, fields, api


class desarrollador(models.Model):
    _name = 'desarrollo_software.desarrollador'
    _description = 'desarrollo_software.desarrollador'

    name = fields.Char()
    rol = fields.Char()
    tasa_horaria_coste = fields.Float()

    registros_tiempo_id = fields.One2many(
        'desarrollo_software.registro_tiempo',
        'desarrollador_id'
    )

    tareas_ids = fields.Many2many(
        'desarrollo_software.tarea',
        string = 'Tareas'
    )